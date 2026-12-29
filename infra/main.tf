locals {
  prefixe = "${var.environnement}-roombook"
}
resource "docker_network" "reseau" {
  name = "${local.prefixe}-net"
}
resource "docker_volume" "pgdata" {
  name = "${local.prefixe}-pgdata"
}
resource "docker_image" "postgres" {
  name         = "postgres:16"
  keep_locally = true
}
resource "docker_image" "adminer" {
  name         = "adminer"
  keep_locally = true
}
resource "docker_container" "db" {
  name  = "${local.prefixe}-db"
  image = docker_image.postgres.image_id
  env = [
    "POSTGRES_USER=roombook",
    "POSTGRES_PASSWORD=${var.db_password}",
    "POSTGRES_DB=roombook"
  ]
  volumes {
    volume_name    = docker_volume.pgdata.name
    container_path = "/var/lib/postgresql/data"
  }
  networks_advanced {
    name    = docker_network.reseau.name
    aliases = ["db"]
  }
}
resource "docker_container" "adminer" {
  name  = "${local.prefixe}-adminer"
  image = docker_image.adminer.image_id
  ports {
    internal = 8080
    external = var.port_adminer
  }
  networks_advanced {
    name = docker_network.reseau.name
  }
  depends_on = [docker_container.db]
}
