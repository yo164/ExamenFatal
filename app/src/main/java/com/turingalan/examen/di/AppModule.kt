package com.turingalan.examen.di


import com.turingalan.examen.data.repository.BookInMemoryRepository
import com.turingalan.examen.data.repository.BookRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    abstract  fun bindBookRepository(repository: BookInMemoryRepository) : BookRepository
    // TODO Inyectar dependecias necesarias en la aplicación
}