package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.dto.RequestCadena;
import com.example.demo.service.SortService;

@RestController
@RequestMapping("/api/sort")
public class SortController {

    @Autowired
    SortService service;

    // ---------- BURBUJA ----------
    @PostMapping("/burbuja")
    public int[] bubbleSort(@RequestBody RequestCadena request) {

        String[] partes = request.getCadena().split(",");
        int[] numeros = new int[partes.length];

        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i]);
        }

        return service.bubbleSort(numeros);
    }

    // ---------- INSERTION SORT ----------
    @PostMapping("/insertion")
    public int[] insertionSort(@RequestBody RequestCadena request) {

        String[] partes = request.getCadena().split(",");
        int[] numeros = new int[partes.length];

        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i]);
        }

        return service.insertionSort(numeros);
    }

    // ---------- SELECTION SORT ----------
    @PostMapping("/selection")
    public int[] selectionSort(@RequestBody RequestCadena request) {

        String[] partes = request.getCadena().split(",");
        int[] numeros = new int[partes.length];

        for (int i = 0; i < partes.length; i++) {
            numeros[i] = Integer.parseInt(partes[i]);
        }

        return service.selectionSort(numeros);
    }
}
