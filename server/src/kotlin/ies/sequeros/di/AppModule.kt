package ies.sequeros.di

import ies.sequeros.application.categorias.usecases.*
import ies.sequeros.application.productos.usecases.*
import ies.sequeros.domain.repositories.ICategoriaRepository
import ies.sequeros.domain.repositories.IProductoRepository
import ies.sequeros.infrastructure.repositories.JPACategoriaRepository  
import ies.sequeros.infrastructure.repositories.JPAProductoRepository
import jakarta.persistence.EntityManagerFactory
import jakarta.persistence.Persistence
import org.koin.dsl.module
import org.koin.dsl.onClose

val appModulo = module {
    single<EntityManagerFactory> {
        try{
        Persistence.createEntityManagerFactory("UnidadPersistencia")
        } catch (e: Exception) {
            println("Error al crear EntityManagerFactory: ${e.message}")
            throw e
        }
    }.onClose {
        it?.close()
    }

    // Repositorios
    single<ICategoriaRepository> { 
        try{
            JPACategoriaRepository(get())
        }
    
        catch (e: Exception) {
                println("Error al crear JPACategoriaRepository: ${e.message}")
                throw e
            }
        }

    single<IProductoRepository> { 
        try {
            JPAProductoRepository(get())
        } catch (e: Exception) {
            println("Error al crear JPAProductoRepository: ${e.message}")
            throw e
        }
    }

    // Casos de Uso de Categorías - Factory
    factory { GetAllCategoriaUseCase(get()) }
    factory { GetCategoriaUseCase(get()) }
    factory { AddCategoriaUseCase(get()) }
    factory { UpdateCategoriaUseCase(get()) }
    factory { DeleteCategoriaUseCase(get()) }

    // Casos de Uso de Productos - Factory
    factory { GetAllProductoUseCase(get()) }
    factory { GetProductoUseCase(get()) }
    factory { AddProductoUseCase(get()) }
    factory { UpdateProductoUseCase(get()) }
    factory { DeleteProductoUseCase(get()) }
}
