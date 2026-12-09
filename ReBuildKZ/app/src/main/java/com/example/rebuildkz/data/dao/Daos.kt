package com.example.rebuildkz.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.CategoryEntity
import com.example.rebuildkz.data.entity.ChatEntity
import com.example.rebuildkz.data.entity.CityEntity
import com.example.rebuildkz.data.entity.ComplaintEntity
import com.example.rebuildkz.data.entity.FavoriteEntity
import com.example.rebuildkz.data.entity.MaterialEntity
import com.example.rebuildkz.data.entity.MessageEntity
import com.example.rebuildkz.data.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE id = :id")
    fun observeById(id: Long): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getById(id: Long): UserEntity?

    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    suspend fun getByEmail(email: String): UserEntity?

    @Query("SELECT COUNT(*) FROM users")
    suspend fun count(): Int

    @Insert
    suspend fun insert(user: UserEntity): Long

    @Update
    suspend fun update(user: UserEntity)

    @Query("UPDATE users SET isBlocked = :blocked WHERE id = :id")
    suspend fun setBlocked(id: Long, blocked: Boolean)

    @Query("UPDATE users SET role = :role WHERE id = :id")
    suspend fun setRole(id: Long, role: String)
}

@Dao
interface CategoryDao {
    @Query("SELECT * FROM categories ORDER BY sortOrder, nameKk")
    fun observeAll(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories ORDER BY sortOrder, nameKk")
    suspend fun getAll(): List<CategoryEntity>

    @Query("SELECT * FROM categories WHERE id = :id")
    suspend fun getById(id: Long): CategoryEntity?

    @Insert
    suspend fun insert(category: CategoryEntity): Long

    @Update
    suspend fun update(category: CategoryEntity)

    @Delete
    suspend fun delete(category: CategoryEntity)
}

@Dao
interface CityDao {
    @Query("SELECT * FROM cities ORDER BY nameKk")
    fun observeAll(): Flow<List<CityEntity>>

    @Query("SELECT * FROM cities ORDER BY nameKk")
    suspend fun getAll(): List<CityEntity>

    @Query("SELECT * FROM cities WHERE id = :id")
    suspend fun getById(id: Long): CityEntity?

    @Insert
    suspend fun insert(city: CityEntity): Long

    @Update
    suspend fun update(city: CityEntity)

    @Delete
    suspend fun delete(city: CityEntity)
}

@Dao
interface MaterialDao {
    @Query("SELECT * FROM materials ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<MaterialEntity>>

    @Query("SELECT * FROM materials WHERE status = :status ORDER BY createdAt DESC")
    fun observeByStatus(status: String): Flow<List<MaterialEntity>>

    @Query("SELECT * FROM materials WHERE sellerId = :sellerId ORDER BY createdAt DESC")
    fun observeBySeller(sellerId: Long): Flow<List<MaterialEntity>>

    @Query("SELECT * FROM materials WHERE id = :id")
    fun observeById(id: Long): Flow<MaterialEntity?>

    @Query("SELECT * FROM materials WHERE id = :id")
    suspend fun getById(id: Long): MaterialEntity?

    @Query("SELECT COUNT(*) FROM materials")
    suspend fun count(): Int

    @Query("SELECT COUNT(*) FROM materials WHERE status = :status")
    suspend fun countByStatus(status: String): Int

    @Query("SELECT COUNT(*) FROM materials WHERE isFree = 1")
    suspend fun countFree(): Int

    @Insert
    suspend fun insert(material: MaterialEntity): Long

    @Update
    suspend fun update(material: MaterialEntity)

    @Query("DELETE FROM materials WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query(
        """
        SELECT * FROM materials
        WHERE status = 'APPROVED'
        AND (:query = '' OR title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%')
        AND (:cityId = 0 OR cityId = :cityId)
        AND (:categoryId = 0 OR categoryId = :categoryId)
        AND (:condition = '' OR condition = :condition)
        AND (:freeFilter = 0 OR (:freeFilter = 1 AND isFree = 1) OR (:freeFilter = 2 AND isFree = 0))
        AND (:minPrice < 0 OR price >= :minPrice)
        AND (:maxPrice < 0 OR price <= :maxPrice)
        ORDER BY createdAt DESC
        """
    )
    fun search(
        query: String,
        cityId: Long,
        categoryId: Long,
        condition: String,
        freeFilter: Int,
        minPrice: Double,
        maxPrice: Double
    ): Flow<List<MaterialEntity>>
}

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites WHERE userId = :userId")
    fun observeByUser(userId: Long): Flow<List<FavoriteEntity>>

    @Query("SELECT materialId FROM favorites WHERE userId = :userId")
    fun observeMaterialIds(userId: Long): Flow<List<Long>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(favorite: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE userId = :userId AND materialId = :materialId")
    suspend fun delete(userId: Long, materialId: Long)

    @Query("SELECT COUNT(*) FROM favorites WHERE userId = :userId AND materialId = :materialId")
    suspend fun exists(userId: Long, materialId: Long): Int
}

@Dao
interface ChatDao {
    @Query("SELECT * FROM chats WHERE buyerId = :userId OR sellerId = :userId ORDER BY updatedAt DESC")
    fun observeForUser(userId: Long): Flow<List<ChatEntity>>

    @Query("SELECT * FROM chats WHERE id = :id")
    fun observeById(id: Long): Flow<ChatEntity?>

    @Query("SELECT * FROM chats WHERE id = :id")
    suspend fun getById(id: Long): ChatEntity?

    @Query("SELECT * FROM chats WHERE materialId = :materialId AND buyerId = :buyerId LIMIT 1")
    suspend fun find(materialId: Long, buyerId: Long): ChatEntity?

    @Insert
    suspend fun insert(chat: ChatEntity): Long

    @Update
    suspend fun update(chat: ChatEntity)
}

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE chatId = :chatId ORDER BY createdAt ASC")
    fun observeByChat(chatId: Long): Flow<List<MessageEntity>>

    @Insert
    suspend fun insert(message: MessageEntity): Long
}

@Dao
interface ComplaintDao {
    @Query("SELECT * FROM complaints ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<ComplaintEntity>>

    @Query("SELECT * FROM complaints WHERE status = :status ORDER BY createdAt DESC")
    fun observeByStatus(status: String): Flow<List<ComplaintEntity>>

    @Query("SELECT COUNT(*) FROM complaints WHERE status = 'OPEN'")
    suspend fun countOpen(): Int

    @Insert
    suspend fun insert(complaint: ComplaintEntity): Long

    @Query("UPDATE complaints SET status = :status WHERE id = :id")
    suspend fun setStatus(id: Long, status: String)
}

@Dao
interface AdminLogDao {
    @Query("SELECT * FROM admin_logs ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<AdminLogEntity>>

    @Insert
    suspend fun insert(log: AdminLogEntity): Long
}
