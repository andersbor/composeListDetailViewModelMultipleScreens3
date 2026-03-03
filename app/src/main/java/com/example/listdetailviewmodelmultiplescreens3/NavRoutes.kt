package com.example.listdetailviewmodelmultiplescreens3

sealed class NavRoutes(val route: String) {
    data object List : NavRoutes("list")
    data object Detail : NavRoutes("detail")
    data object Add : NavRoutes("add")
}