
# 🎬 ReelWise – AI Movie Recommendation System

ReelWise is an AI-powered movie recommendation system that uses text embeddings and cosine similarity to recommend movies based on user queries.

## Tech Stack

- **Language:** Java
- **Framework:** Spring Boot, Spring AI
- **AI Integration:** OpenRouter API
- **Algorithm:** Cosine Similarity
- **Build Tool:** Maven

## Features

- AI-powered semantic movie search
- Content-based movie recommendations
- Similar movie discovery
- Top 3 recommendations based on similarity scores
- RESTful APIs

## How It Works

1. Movie descriptions are converted into embeddings.
2. User queries are converted into embeddings.
3. Cosine similarity calculates relevance between vectors.
4. The top 3 matching movies are returned.

## Getting Started

Run the application:

```bash
./mvnw spring-boot:run
```

Configure your OpenRouter API key using environment variables before starting the application.

## Author

**Prince Sahu**
