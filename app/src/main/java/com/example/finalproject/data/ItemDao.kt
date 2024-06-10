package com.example.finalproject.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ItemDao {
    @Query("SELECT * from AccountBook WHERE id = :id")
    fun finding(id: Int): Flow<AccountBook>

    @Query("SELECT * FROM AccountBook ORDER BY year ASC, month ASC, day ASC, hour ASC, minute ASC")
    suspend fun getAllSorted(): List<AccountBook>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun inserting(accountBook: AccountBook)

    @Update
    suspend fun updating(accountBook: AccountBook)

    @Delete
    suspend fun deleting(accountBook: AccountBook)
}
