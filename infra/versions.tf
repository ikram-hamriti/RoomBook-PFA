terraform {
  required_version = ">= 1.6"
  required_providers {
    docker = {
      source  = "kreuzwerker/docker"
      version = "~> 3.0"
    }
  }
}
provider "docker" {
  # Windows Docker Desktop usually detects its named pipe automatically.
  # If required, uncomment:
  # host = "npipe:////./pipe/docker_engine"
}
