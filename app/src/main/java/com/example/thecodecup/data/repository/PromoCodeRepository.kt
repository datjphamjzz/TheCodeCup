package com.example.thecodecup.data.repository

import com.example.thecodecup.data.local.PromoCodeDao
import com.example.thecodecup.data.model.PromoCode

interface PromoCodeRepository {
    suspend fun validateCode(code: String): PromoCode?
}

class PromoCodeRepositoryImpl(
    private val promoCodeDao: PromoCodeDao
) : PromoCodeRepository {
    override suspend fun validateCode(code: String): PromoCode? {
        val promo = promoCodeDao.getByCode(code.trim().uppercase())
        return if (promo != null && promo.isActive) promo else null
    }
}
