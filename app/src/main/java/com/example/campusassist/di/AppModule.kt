package com.example.campusassist.di

import android.content.Context
import androidx.room.Room
import com.example.campusassist.data.local.AppDatabase
import com.example.campusassist.data.local.SessionManager
import com.example.campusassist.data.local.dao.*
import com.example.campusassist.data.repository.*
import com.example.campusassist.domain.repository.*
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, AppDatabase.DATABASE_NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides @Singleton fun provideTicketDao(db: AppDatabase) = db.serviceTicketDao()
    @Provides @Singleton fun provideUserDao(db: AppDatabase) = db.userDao()
    @Provides @Singleton fun provideNotifDao(db: AppDatabase) = db.notificationDao()
    @Provides @Singleton fun provideSessionManager(@ApplicationContext ctx: Context) = SessionManager(ctx)
}

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindTicketRepo(impl: TicketRepositoryImpl): TicketRepository
    @Binds @Singleton abstract fun bindUserRepo(impl: UserRepositoryImpl): UserRepository
    @Binds @Singleton abstract fun bindNotifRepo(impl: NotificationRepositoryImpl): NotificationRepository
}