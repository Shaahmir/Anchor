package com.app.anchor.data

class AnchorRepository(private val anchorDao: AnchorDao) {

    suspend fun insertHolding(holding: Holdings){
        anchorDao.insertHolding(holding)
    }

    fun getHoldings() = anchorDao.getHoldings()
    fun getHolding(id: String) = anchorDao.getHolding(id)

    suspend fun updateHolding(holding: Holdings){
        anchorDao.updateHolding(holding)
    }

    suspend fun deleteHolding(holding: Holdings){
        anchorDao.deleteHolding(holding)
    }
}
