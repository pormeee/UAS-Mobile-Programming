package com.example.endemikdb.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.endemikdb.dao.EndemikDao;
import com.example.endemikdb.model.Endemik;

@Database(
        entities = {Endemik.class},
        version = 1,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract EndemikDao endemikDao();

    private static AppDatabase INSTANCE;

    public static AppDatabase getDatabase(Context context) {

        if (INSTANCE == null) {

            INSTANCE = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "endemik_db")
                    .allowMainThreadQueries()
                    .build();
        }

        return INSTANCE;
    }
}