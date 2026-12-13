package com.ejemplo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GastoRepository {

    private static final String FICHERO = "gastos.txt";

    public List<Gasto> cargar() {
        List<Gasto> gastos = new ArrayList<>();
        File f = new File(FICHERO);
        if (!f.exists()) return gastos;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(";");
                if (partes.length == 4) {
                    gastos.add(new Gasto(
                            Double.parseDouble(partes[0]),
                            partes[1],
                            partes[2],
                            partes[3]
                    ));
                }
            }
        } catch (Exception e) {
            System.out.println("Aviso: no se pudo leer el archivo, empiezo vacío.");
        }
        return gastos;
    }

    public void guardar(List<Gasto> gastos) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHERO))) {
            for (Gasto g : gastos) {
                bw.write(g.cantidad() + ";" + g.categoria() + ";" + g.descripcion() + ";" + g.fecha());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error guardando: " + e.getMessage());
        }
    }

    public List<Gasto> add(Gasto g) {
        List<Gasto> gastos = cargar();
        gastos.add(g);
        guardar(gastos);
        return gastos;
    }
}