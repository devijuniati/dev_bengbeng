package com.example.dev_bengbeng

import retrofit2.Response
import retrofit2.http.*

interface SupabaseApiService {

    // --- 1. USERS (Register & Login) ---
    @Headers("Prefer: return=representation")
    @POST("users")
    suspend fun registerUser(@Body user: UserModel): Response<List<UserModel>>

    @GET("users")
    suspend fun loginUser(
        @Query("email") emailFilter: String,       // Format: "eq.devi@gmail.com"
        @Query("password") passwordFilter: String  // Format: "eq.123456"
    ): Response<List<UserModel>>

    @GET("users")
    suspend fun loginByUsername(
        @Query("username") usernameFilter: String, // Format: "eq.devi"
        @Query("password") passwordFilter: String  // Format: "eq.123456"
    ): Response<List<UserModel>>

    // --- 2. NOTES (CRUD Topik 1) ---
    @GET("notes?select=*&order=id.desc")
    suspend fun getNotes(): Response<List<NoteModel>>

    @Headers("Prefer: return=representation")
    @POST("notes")
    suspend fun createNote(@Body note: NoteModel): Response<List<NoteModel>>

    @Headers("Prefer: return=representation")
    @PATCH("notes")
    suspend fun updateNote(
        @Query("id") idFilter: String, // Format: "eq.1"
        @Body note: NoteModel
    ): Response<List<NoteModel>>

    @DELETE("notes")
    suspend fun deleteNote(
        @Query("id") idFilter: String  // Format: "eq.1"
    ): Response<Unit>

    // --- 3. MESSAGES (CRUD Topik 2) ---
    @GET("messages?select=*&order=id.desc")
    suspend fun getMessages(): Response<List<MessageModel>>

    @Headers("Prefer: return=representation")
    @POST("messages")
    suspend fun createMessage(@Body message: MessageModel): Response<List<MessageModel>>

    @Headers("Prefer: return=representation")
    @PATCH("messages")
    suspend fun updateMessage(
        @Query("id") idFilter: String, // Format: "eq.1"
        @Body message: MessageModel
    ): Response<List<MessageModel>>

    @DELETE("messages")
    suspend fun deleteMessage(
        @Query("id") idFilter: String  // Format: "eq.1"
    ): Response<Unit>
}