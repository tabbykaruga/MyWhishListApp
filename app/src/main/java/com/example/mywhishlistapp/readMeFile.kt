package com.example.mywhishlistapp



//🔄 Flow of data
//
//1. UI (Compose / ViewModel) calls Graph.wishRepository.addAWish(wish).
//2. Repository delegates → DAO (wishDAO.addAWish()).
//3. DAO runs SQL query (insert, update, delete, or select).
//4. If query returns a Flow, Room automatically emits changes when the DB updates.

//⚡ Why this setup?
//Graph = simple dependency injection.
//Repository = separates DB logic from UI logic.
//DAO = defines actual queries (SQL).
//RoomDatabase = database holder.
