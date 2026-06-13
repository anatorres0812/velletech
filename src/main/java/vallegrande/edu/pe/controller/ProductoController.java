package controller;

import dao.ProductoDAO;
import model.Producto;

import java.util.ArrayList;

public class ProductoController {

    ProductoDAO dao = new ProductoDAO();

    public ArrayList<Producto> listar() {
        return dao.listar();
    }
}