package com.back.global.pagination

class Page<T>(val page: Int, val count: Int, val data: List<T>)