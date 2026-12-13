package com.gestor;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private static final GastoRepository repo = new GastoRepository();
    private static final IaService ia = new IaService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Gestor de gastos. Comandos: add, list, summary, advice, exit");

        while (true) {
            System.out.print("> ");
            String linea = sc.nextLine().trim();
            if (linea.isEmpty()) continue;

            String[] partes = linea.split(" ", 2);
            String cmd = partes[0].toLowerCase();

            switch (cmd) {
                case "add" -> {
                    if (partes.length < 2) { System.out.println("Uso: add <cantidad> <categoria> <descripcion>"); break; }
                    String[] p = partes[1].split(" ", 3);
                    if (p.length < 2) { System.out.println("Uso: add <cantidad> <categoria> [descripcion]"); break; }
                    try {
                        double cant = Double.parseDouble(p[0]);
                        String cat = p[1];
                        String desc = p.length > 2 ? p[2] : "";
                        repo.add(new Gasto(cant, cat, desc, LocalDate.now().toString()));
                        System.out.println("Añadido: " + cant + " € en " + cat);
                    } catch (NumberFormatException e) {
                        System.out.println("La cantidad no es un número válido.");
                    }
                }
                case "list" -> {
                    List<Gasto> gastos = repo.cargar();
                    if (gastos.isEmpty()) { System.out.println("No hay gastos."); break; }
                    for (Gasto g : gastos)
                        System.out.printf("%s | %8.2f € | %-10s | %s%n", g.fecha(), g.cantidad(), g.categoria(), g.descripcion());
                }
                case "summary" -> {
                    List<Gasto> gastos = repo.cargar();
                    if (gastos.isEmpty()) { System.out.println("No hay gastos."); break; }
                    Map<String, Double> porCat = gastos.stream()
                            .collect(Collectors.groupingBy(Gasto::categoria, Collectors.summingDouble(Gasto::cantidad)));
                    double total = porCat.values().stream().mapToDouble(Double::doubleValue).sum();
                    porCat.entrySet().stream()
                            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                            .forEach(e -> System.out.printf("%-12s %8.2f €  (%.1f%%)%n",
                                    e.getKey(), e.getValue(), e.getValue() / total * 100));
                    System.out.printf("%-12s %8.2f €%n", "TOTAL", total);
                }
                case "advice" -> {
                    List<Gasto> gastos = repo.cargar();
                    if (gastos.isEmpty()) { System.out.println("No hay gastos que analizar."); break; }
                    Map<String, Double> porCat = gastos.stream()
                            .collect(Collectors.groupingBy(Gasto::categoria, Collectors.summingDouble(Gasto::cantidad)));
                    StringBuilder sb = new StringBuilder();
                    porCat.forEach((k, v) -> sb.append(k).append(": ").append(String.format("%.2f", v)).append(" €\n"));
                    System.out.println("Consultando IA...");
                    System.out.println(ia.consejos(sb.toString()));
                }
                case "exit" -> { System.out.println("Adiós."); return; }
                default -> System.out.println("Comando no reconocido: " + cmd);
            }
        }
    }
}