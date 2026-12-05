package com.typeflow.typeflow.repository;

import com.typeflow.typeflow.model.TypingResult;
import org.springframework.stereotype.Repository;
import com.zc.component.zcql.ZCQL;
import com.zc.component.object.ZCObject;
import com.zc.component.object.ZCTable;
import com.zc.component.object.ZCRowObject;
import com.zc.component.object.ZCRowPagedResponse;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TypingRepository {

    private ZCTable getTable() throws Exception {
        return ZCObject.getInstance()
                .getTable("typing_result");
    }

    public TypingResult save(TypingResult result) {

        try {
            ZCTable table = getTable();

            ZCRowObject row = ZCRowObject.getInstance();

            row.set("user_id", result.userId);
            row.set("total_words", result.totalWords);
            row.set("correct_words", result.correctWords);
            row.set("incorrect_words", result.incorrectWords);
            row.set("wpm", result.wpm);
            row.set("accuracy", result.accuracy);

            ZCRowObject insertedRow = table.insertRow(row);

            result.id = Long.parseLong(
                    insertedRow.get("ROWID").toString()
            );

            return result;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to save typing result", e);
        }
    }

    public List<TypingResult> findByUserId(Long userId) {

        List<TypingResult> results = new ArrayList<>();

        if (userId == null) {
            throw new IllegalArgumentException("User ID is required");
        }

        try {
            String query = "SELECT * FROM typing_result WHERE user_id = "
                    + userId;

            List<ZCRowObject> rows =
                    ZCQL.getInstance().executeQuery(query);

            for (ZCRowObject row : rows) {

                TypingResult result = new TypingResult();

                result.id = Long.parseLong(
                        row.get("ROWID").toString());

                result.userId = Long.parseLong(
                        row.get("user_id").toString());

                result.totalWords = Integer.parseInt(
                        row.get("total_words").toString());

                result.correctWords = Integer.parseInt(
                        row.get("correct_words").toString());

                result.incorrectWords = Integer.parseInt(
                        row.get("incorrect_words").toString());

                result.wpm = Integer.parseInt(
                        row.get("wpm").toString());

                result.accuracy = Double.parseDouble(
                        row.get("accuracy").toString());

                results.add(result);
            }

            return results;

        } catch (Exception e) {
            throw new RuntimeException(
                    "Failed to retrieve user typing results", e);
        }
    }
}