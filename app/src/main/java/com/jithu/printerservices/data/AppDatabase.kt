package com.jithu.printerservices.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Update

// Entities
@Entity(tableName = "AppOrder")
data class AppOrder(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val customer: String,
    val fileName: String?,
    val description: String?,
    val quantity: Int,
    val amount: Double,
    val paidAmount: Double = 0.0, // New field for partial payments
    val doubleSided: Boolean = true,
    val spiral: Boolean,
    val dueDate: String,
    val addedTime: String,
    val amountReceived: Boolean = false, // Kept for backward compat/logic, but paidAmount is primary now
    val completed: Boolean = false
)

@Entity(tableName = "PinConfig")
data class PinConfig(
    @PrimaryKey val id: Int = 1,
    val hash: String // hashed PIN
)

// DAOs
@Dao
interface OrderDao {
    @Query("SELECT * FROM AppOrder ORDER BY dueDate ASC")
    suspend fun getAll(): List<AppOrder>

    @Query("SELECT * FROM AppOrder WHERE completed = 0 ORDER BY dueDate ASC")
    suspend fun getPendingOrders(): List<AppOrder>

    @Insert
    suspend fun insert(order: AppOrder)

    @Update
    suspend fun update(order: AppOrder)

    @Delete
    suspend fun delete(order: AppOrder)
}

@Dao
interface PinDao {
    @Query("SELECT * FROM PinConfig WHERE id=1")
    suspend fun getPin(): PinConfig?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun setPin(pin: PinConfig)
}

// Database
@Database(entities = [AppOrder::class, PinConfig::class], version = 3, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun orderDao(): OrderDao
    abstract fun pinDao(): PinDao
}
