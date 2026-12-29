variable "environnement" {
  description = "Nom de l'environnement"
  type        = string
  default     = "dev"
  validation {
    condition     = contains(["dev", "recette", "prod"], var.environnement)
    error_message = "Choisir dev, recette ou prod."
  }
}
variable "port_adminer" {
  type    = number
  default = 8080
}
variable "db_password" {
  type      = string
  sensitive = true
}
