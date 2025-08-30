package com.example.todo

import androidx.room.*

@Dao
interface DAO {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(entity: Entity): Long

    @Update
    suspend fun updateTask(entity: Entity): Int

    @Delete
    suspend fun deleteTask(entity: Entity): Int

    @Query("Delete from to_do")
    suspend fun deleteAll(): Int

    @Query("Select * from to_do")
    suspend fun getTasks():List<CardInfo>

}