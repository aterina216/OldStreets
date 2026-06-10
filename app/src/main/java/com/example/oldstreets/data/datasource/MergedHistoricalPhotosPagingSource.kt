package com.example.oldstreets.data.datasource

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.oldstreets.domain.model.HistoricalPhoto
import kotlin.jvm.Throws

class MergedHistoricalPhotosPagingSource(
    private val sources: List<PagingSource<Int, HistoricalPhoto>>
): PagingSource<Int, HistoricalPhoto>() {
    override fun getRefreshKey(state: PagingState<Int, HistoricalPhoto>): Int? {
        return state.anchorPosition?.let {
                anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, HistoricalPhoto> {
        val pageKey = params.key ?: 1
        val loadSize = params.loadSize

        Log.d("MERGED", "Load page $pageKey from ${sources.size} sources")

        val results = sources.map{
                source ->
            try {
                source.load(
                    LoadParams.Refresh(
                        key = pageKey,
                        loadSize = loadSize,
                        placeholdersEnabled = false
                    )
                )
            }
            catch (e: Exception) {
                LoadResult.Error(e)
            }
        }

        val allPhotos = mutableListOf<HistoricalPhoto>()
        var anyNextKe: Int? = null
        var error: Throwable? = null

        results.forEach {
                result ->
            when(result) {
                is LoadResult.Page -> {
                    Log.d("MERGED", "Got ${result.data.size} photos from a source")
                    allPhotos.addAll(result.data)
                    if(result.nextKey != null) {
                        anyNextKe = maxOf((anyNextKe ?: result.nextKey)!!, result.nextKey!!)
                    }
                }
                is LoadResult.Error -> {
                    if (error == null) error = result.throwable
                }
                is LoadResult.Invalid -> {
                    if (error == null) error = RuntimeException("Source invalidated")
                }
            }
        }
        return if (allPhotos.isEmpty() && error != null) {
            LoadResult.Error(error)
        }
        else {
            LoadResult.Page(
                data = allPhotos,
                prevKey = if (pageKey > 1) pageKey - 1 else null,
                nextKey = if (anyNextKe != null) pageKey + 1 else null
            )
        }
    }

}