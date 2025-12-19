package com.example.sushi.ViewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.sushi.Model.Product;

import java.util.ArrayList;
import java.util.List;

public class CartViewModel extends ViewModel {

    private static MutableLiveData<List<Product>> cartList = new MutableLiveData<>(new ArrayList<>());





    public void addToCart(Product product) {
        List<Product> current = cartList.getValue();
        if (current != null && !inCart(product)){
            product.quantity = 1;
            current.add(product);
            cartList.setValue(new ArrayList<>(current));
        }
        updateCart(current);
    }


    public void removeFromCart(Product product ){
        List<Product> current = cartList.getValue();

        if (current != null){
            current.removeIf(p -> p.id == product.id);
            cartList.setValue(new ArrayList<>(current));
        }
        updateCart(current);
    }

   public void toggleCart(Product product){

        if(inCart(product)){
            removeFromCart(product);
        }else {
            addToCart(product);
        }
    }



    public boolean inCart(Product product){
        List<Product> current = cartList.getValue();
        return current != null && current.stream()
                .anyMatch(p -> p.id == product.id);
    }




    public void increaseProductQuantity(Product product){
        List<Product> current = cartList.getValue();

        if (current != null) {
            for (Product p : current) {
                if (p.id == product.id) {
                    p.quantity++;
                    break;
                }
            }
            ;
        }
        cartList.setValue(current);
        updateCart(current);
    }

    public void decreaseProductQuantity(Product product){
        List<Product> current = cartList.getValue();

        if(current != null){
            for (Product p : current){
                if(p.id == product.id && p.quantity > 1){
                    p.quantity--;
                    break;
                }
            }
        }
        cartList.setValue(current);
        updateCart(current);
    }


    private void updateCart(List<Product> current) {
        cartList.setValue(new ArrayList<>(current));
    }

    public LiveData<List<Product>> getCart(){ return cartList; }
}
