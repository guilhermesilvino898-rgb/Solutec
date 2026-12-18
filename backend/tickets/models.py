from django.db import models

class Ticket(models.Model):
    STATUS_CHOICES = [
        ("open", "Aberto"), ("in_progress", "Em andamento"),
        ("waiting", "Aguardando"), ("resolved", "Resolvido"),
        ("cancelled", "Cancelado"),
    ]
    PRIORITY_CHOICES = [
        ("low", "Baixa"), ("normal", "Normal"),
        ("high", "Alta"), ("urgent", "Urgente"),
    ]
    title = models.CharField(max_length=180)
    description = models.TextField(blank=True)
    requester = models.CharField(max_length=120, blank=True)
    technician = models.CharField(max_length=120, blank=True)
    priority = models.CharField(max_length=10, choices=PRIORITY_CHOICES, default="normal")
    status = models.CharField(max_length=15, choices=STATUS_CHOICES, default="open")
    created_at = models.DateTimeField(auto_now_add=True)
    updated_at = models.DateTimeField(auto_now=True)

    def __str__(self):
        return f"#{self.pk} — {self.title}"
