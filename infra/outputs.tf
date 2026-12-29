output "url_adminer" {
  value = "http://localhost:${var.port_adminer}"
}
output "reseau" {
  value = docker_network.reseau.name
}
