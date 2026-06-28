package com.example.endemikdb.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.endemikdb.model.Endemik;

import java.util.List;

@Dao
public interface EndemikDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertAll(List<Endemik> data);

    @Query("SELECT * FROM endemik")
    List<Endemik> getAll();

    @Query("SELECT * FROM endemik WHERE tipe='Hewan'")
    List<Endemik> getHewan();

    @Query("SELECT * FROM endemik WHERE tipe='Tumbuhan'")
    List<Endemik> getTumbuhan();

    @Query("SELECT * FROM endemik WHERE favorite=1")
    List<Endemik> getFavorite();

    @Query("SELECT COUNT(*) FROM endemik")
    int getCount();

    @Query("SELECT * FROM endemik WHERE id = :id")
    Endemik getById(String id);

    @Query("SELECT * FROM endemik WHERE nama LIKE '%' || :keyword || '%'")
    List<Endemik> search(String keyword);


    @Update
    void update(Endemik endemik);
}