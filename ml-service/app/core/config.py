from pydantic_settings import BaseSettings
from typing import List, Optional
import os

class Settings(BaseSettings):
    # Application settings
    APP_NAME: str = "Knowledge Platform ML Service"
    VERSION: str = "1.0.0"
    DEBUG: bool = False
    
    # Server settings
    HOST: str = "0.0.0.0"
    PORT: int = 8000
    
    # CORS settings
    ALLOWED_ORIGINS: List[str] = [
        "http://localhost:3000",
        "http://localhost:8080",
        "http://127.0.0.1:3000",
        "http://127.0.0.1:8080"
    ]
    ALLOWED_HOSTS: List[str] = ["*"]
    
    # Database settings
    DATABASE_URL: str = "postgresql://postgres:password@localhost:5432/knowledge_platform"
    
    # Redis settings
    REDIS_URL: str = "redis://localhost:6379"
    
    # ML Model settings
    MODEL_CACHE_DIR: str = "./models"
    DEVICE: str = "cpu"  # "cpu" or "cuda"
    
    # Text verification models
    PLAGIARISM_MODEL: str = "sentence-transformers/all-MiniLM-L6-v2"
    FACT_CHECKING_MODEL: str = "facebook/bart-large-cnn"
    SENTIMENT_MODEL: str = "cardiffnlp/twitter-roberta-base-sentiment-l14"
    
    # Image verification models
    IMAGE_VERIFICATION_MODEL: str = "microsoft/resnet-50"
    FACE_DETECTION_MODEL: str = "opencv"
    
    # Blockchain settings
    BLOCKCHAIN_RPC_URL: str = "https://polygon-rpc.com"
    CONTRACT_ADDRESS: Optional[str] = None
    PRIVATE_KEY: Optional[str] = None
    
    # IPFS settings
    IPFS_GATEWAY: str = "https://ipfs.io/ipfs/"
    IPFS_API_URL: str = "https://api.ipfs.io"
    
    # API settings
    API_KEY_HEADER: str = "X-API-Key"
    API_KEY: Optional[str] = None
    
    # Logging settings
    LOG_LEVEL: str = "INFO"
    LOG_FORMAT: str = "%(asctime)s - %(name)s - %(levelname)s - %(message)s"
    
    # Rate limiting
    RATE_LIMIT_PER_MINUTE: int = 100
    
    # Verification settings
    MIN_CONFIDENCE_SCORE: float = 0.7
    MAX_CONTENT_LENGTH: int = 10000  # characters
    
    # Expert verification settings
    MIN_EXPERTS: int = 3
    CONSENSUS_THRESHOLD: float = 0.7
    REWARD_AMOUNT: int = 50
    
    class Config:
        env_file = ".env"
        case_sensitive = True

# Create settings instance
settings = Settings()

# Override with environment variables if present
if os.getenv("DEBUG"):
    settings.DEBUG = os.getenv("DEBUG").lower() == "true"

if os.getenv("DEVICE"):
    settings.DEVICE = os.getenv("DEVICE")

if os.getenv("DATABASE_URL"):
    settings.DATABASE_URL = os.getenv("DATABASE_URL")

if os.getenv("REDIS_URL"):
    settings.REDIS_URL = os.getenv("REDIS_URL")

if os.getenv("BLOCKCHAIN_RPC_URL"):
    settings.BLOCKCHAIN_RPC_URL = os.getenv("BLOCKCHAIN_RPC_URL")

if os.getenv("CONTRACT_ADDRESS"):
    settings.CONTRACT_ADDRESS = os.getenv("CONTRACT_ADDRESS")

if os.getenv("PRIVATE_KEY"):
    settings.PRIVATE_KEY = os.getenv("PRIVATE_KEY")
