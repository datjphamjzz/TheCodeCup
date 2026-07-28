package com.example.thecodecup.data.repository

import com.example.thecodecup.data.model.UserProfile
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getProfile(): Flow<UserProfile?>
    suspend fun getProfileOnce(): UserProfile?
    suspend fun saveProfile(profile: UserProfile)
}

class UserRepositoryImpl(
    private val userProfileDao: com.example.thecodecup.data.local.UserProfileDao
) : UserRepository {
    override fun getProfile(): Flow<UserProfile?> = userProfileDao.getProfile()

    override suspend fun getProfileOnce(): UserProfile? = userProfileDao.getProfileOnce()

    override suspend fun saveProfile(profile: UserProfile) = userProfileDao.insert(profile)
}
