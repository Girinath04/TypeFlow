let originalParagraph = "";
let selectedDuration = 30;
let timeLeft = 30;
let timer;
let isTestRunning = false;

async function startTest() {

    if (isTestRunning) {
        return;
    }

    isTestRunning = true;
    document.getElementById("total").innerText = 0;
    document.getElementById("wpm").innerText = 0;
    document.getElementById("accuracy").innerText = 0;

    clearInterval(timer);

    const response = await fetch("/api/paragraph");

    originalParagraph = await response.text();

    document.getElementById("paragraph").innerText =
        originalParagraph;

    const input = document.getElementById("typingInput");

    input.value = "";
    input.disabled = false;
    input.focus();

    document.getElementById("correct").innerText = 0;
    document.getElementById("incorrect").innerText = 0;

    timeLeft = selectedDuration;

    document.getElementById("timer").innerText = timeLeft;

    startTimer();
}

function startTimer() {

    timer = setInterval(function () {

        timeLeft--;

        document.getElementById("timer").innerText = timeLeft;

        calculateStats();

        if (timeLeft <= 0) {
            endTest();
        }

    }, 1000);
}

function endTest() {

    clearInterval(timer);

    calculateWords(true);
    calculateStats();

    document.getElementById("typingInput").disabled = true;

    isTestRunning = false;

    submitResult();
}

document.getElementById("typingInput")
    .addEventListener("input", function () {

        calculateWords(false);
        calculateStats();

    });
function calculateWords(isFinished) {

    let typedText = document.getElementById("typingInput").value;

    let originalWords = originalParagraph.trim().split(/\s+/);

    let typedWords = typedText.trim() === ""
        ? []
        : typedText.trim().split(/\s+/);

    if (!isFinished && !/\s$/.test(typedText)) {
        typedWords.pop();
    }

    let correct = 0;
    let incorrect = 0;

    for (let i = 0; i < typedWords.length; i++) {

        if (typedWords[i] === originalWords[i]) {
            correct++;
        } else {
            incorrect++;
        }
    }

    document.getElementById("total").innerText = typedWords.length;
    document.getElementById("correct").innerText = correct;
    document.getElementById("incorrect").innerText = incorrect;
}

function calculateStats() {

    let totalWords = Number(
        document.getElementById("total").innerText
    );

    let correctWords = Number(
        document.getElementById("correct").innerText
    );

    let elapsedTime = (selectedDuration - timeLeft) / 60;

    let wpm = elapsedTime > 0
        ? Math.round(correctWords / elapsedTime)
        : 0;

    let accuracy = totalWords > 0
        ? ((correctWords / totalWords) * 100).toFixed(2)
        : 0;

    document.getElementById("wpm").innerText = wpm;

    document.getElementById("accuracy").innerText = accuracy;
}

async function submitResult() {

    const result = {

        totalWords: Number(
            document.getElementById("total").innerText
        ),

        correctWords: Number(
            document.getElementById("correct").innerText
        ),

        incorrectWords: Number(
            document.getElementById("incorrect").innerText
        ),

        wpm: Number(
            document.getElementById("wpm").innerText
        ),

        accuracy: Number(
            document.getElementById("accuracy").innerText
        )
    };

    // Prevent saving empty typing results
    if (result.totalWords <= 0) {
        console.log("Empty typing result. Not saved.");
        return;
    }

    const response = await fetch("/api/results", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(result)
    });

    const message = await response.text();

    if (response.ok) {
        loadResults();
    }

    console.log(message);
}

async function loadResults() {

    const response = await fetch("/api/results");

    const results = await response.json();

    const historyBody = document.getElementById("historyBody");

    historyBody.innerHTML = "";

    results.forEach(result => {

        historyBody.innerHTML += `
            <tr>
                <td>${result.id}</td>
                <td>${result.totalWords}</td>
                <td>${result.correctWords}</td>
                <td>${result.incorrectWords}</td>
                <td>${result.wpm}</td>
                <td>${result.accuracy}%</td>
            </tr>
        `;

    });
}
function selectDuration(seconds, button) {

    if (isTestRunning) {
        return;
    }

    selectedDuration = seconds;
    timeLeft = seconds;

    document.getElementById("timer").innerText = timeLeft;

    document.querySelectorAll(".duration-btn")
        .forEach(btn => {
            btn.classList.remove("active");
        });

    button.classList.add("active");
}

loadResults();