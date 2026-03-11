package com.dgp.turismomvc.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.data.mongodb.core.MongoTemplate;

/**
 * Configuración FORZADA de MongoDB Atlas.
 * Esta clase ignora application.yaml y fuerza la conexión directamente.
 */
@Configuration
public class MongoConfigForced extends AbstractMongoClientConfiguration {

    private static final String MONGO_URI = "mongodb+srv://darios252553_db_user:s640L1pWzLmA2ssK@cluster0.y0zr3an.mongodb.net/Turismo_mvc?retryWrites=true&w=majority&appName=Cluster0";

    // ⚠️ CAMBIA ESTA URI CON TU PASSWORD REAL
    private static final String DATABASE_NAME = "Turismo_mvc";

    @Override
    protected String getDatabaseName() {
        return DATABASE_NAME;
    }

    @Override
    @Bean
    @Primary
    public MongoClient mongoClient() {
        System.out.println("\n");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("🔧 FORZANDO CONEXIÓN A MONGODB ATLAS");
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("📡 URI: " + MONGO_URI.replaceAll("://([^:]+):([^@]+)@", "://$1:****@"));
        System.out.println("🗄️  Database: " + DATABASE_NAME);
        System.out.println("═══════════════════════════════════════════════════════════════");
        System.out.println("\n");

        try {
            ConnectionString connectionString = new ConnectionString(MONGO_URI);

            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(connectionString)
                    .build();

            MongoClient client = MongoClients.create(settings);

            // Verificar conexión
            System.out.println("✅ Probando conexión...");
            client.listDatabaseNames().first();
            System.out.println("✅ ¡Conexión exitosa a MongoDB Atlas!");

            return client;

        } catch (Exception e) {
            System.err.println("❌ ERROR AL CONECTAR A MONGODB ATLAS:");
            System.err.println("   " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    @Bean
    @Primary
    //@Override
    public MongoTemplate mongoTemplate() throws Exception {
        return new MongoTemplate(mongoClient(), getDatabaseName());
    }
}