from fastapi import FastAPI, HTTPException, Depends
from fastapi.middleware.cors import CORSMiddleware
from fastapi.middleware.trustedhost import TrustedHostMiddleware
from contextlib import asynccontextmanager
import uvicorn
import logging
from typing import Dict, Any

from app.api.routes import verification, health, models
from app.core.config import settings
from app.core.logging import setup_logging
from app.services.ml_service import MLService

# Setup logging
setup_logging()
logger = logging.getLogger(__name__)

# Global ML service instance
ml_service: MLService = None

@asynccontextmanager
async def lifespan(app: FastAPI):
    """Application lifespan manager"""
    global ml_service
    
    # Startup
    logger.info("Starting ML Service...")
    try:
        ml_service = MLService()
        await ml_service.initialize()
        logger.info("ML Service initialized successfully")
    except Exception as e:
        logger.error(f"Failed to initialize ML Service: {e}")
        raise
    
    yield
    
    # Shutdown
    logger.info("Shutting down ML Service...")
    if ml_service:
        await ml_service.cleanup()
    logger.info("ML Service shutdown complete")

# Create FastAPI app
app = FastAPI(
    title="Knowledge Platform ML Service",
    description="AI/ML verification service for the decentralized knowledge platform",
    version="1.0.0",
    docs_url="/docs",
    redoc_url="/redoc",
    lifespan=lifespan
)

# Add middleware
app.add_middleware(
    CORSMiddleware,
    allow_origins=settings.ALLOWED_ORIGINS,
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)

app.add_middleware(
    TrustedHostMiddleware,
    allowed_hosts=settings.ALLOWED_HOSTS
)

# Include routers
app.include_router(health.router, prefix="/health", tags=["health"])
app.include_router(verification.router, prefix="/verification", tags=["verification"])
app.include_router(models.router, prefix="/models", tags=["models"])

@app.get("/")
async def root() -> Dict[str, Any]:
    """Root endpoint"""
    return {
        "message": "Knowledge Platform ML Service",
        "version": "1.0.0",
        "status": "running",
        "docs": "/docs"
    }

@app.get("/info")
async def info() -> Dict[str, Any]:
    """Service information"""
    return {
        "service": "ML Service",
        "version": "1.0.0",
        "models_loaded": ml_service.get_loaded_models() if ml_service else [],
        "capabilities": [
            "text_verification",
            "plagiarism_detection",
            "fact_checking",
            "content_analysis",
            "sentiment_analysis",
            "image_verification"
        ]
    }

if __name__ == "__main__":
    uvicorn.run(
        "main:app",
        host=settings.HOST,
        port=settings.PORT,
        reload=settings.DEBUG,
        log_level="info"
    )
