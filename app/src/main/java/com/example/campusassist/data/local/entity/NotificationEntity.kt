package com.example.campusassist.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notifications")
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: String,
    val ticketId: Long,
    val title: String,
    val message: String,
    val type: String,          // STATUS_CHANGE, ASSIGNED, SYNC_COMPLETE, CONFLICT
    val isRead: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)