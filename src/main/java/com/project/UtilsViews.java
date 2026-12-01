package com.project;
import java.util.ArrayList;

import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class UtilsViews {

    public static StackPane parentContainer = new StackPane();

    // Add one view to the list
    public static void addView(Class<?> cls, String name, String path) throws Exception {
        boolean defaultView = false;
        FXMLLoader loader = new FXMLLoader(cls.getResource(path));
        Pane view = loader.load();
        ObservableList<Node> children = parentContainer.getChildren();

        if (children.isEmpty()) {
            defaultView = true;
        }

        view.setId(name);
        view.setVisible(defaultView);
        view.setManaged(defaultView);

        // === LÍNEA CLAVE AÑADIDA: Guardamos el controlador dentro de la propia vista ===
        view.setUserData(loader.getController());
        // ==============================================================================

        children.add(view);
    }

    // Get controller by view id (viewId)
    public static Object getController(String viewId) {
        for (Node n : parentContainer.getChildren()) {
            if (n.getId() != null && n.getId().equals(viewId)) {
                // Devolvemos el controlador real asociado directamente a este nodo
                return n.getUserData();
            }
        }
        return null;
    }

    public static void setView(String viewId) {
        ArrayList<Node> list = new ArrayList<>();
        list.addAll(parentContainer.getChildrenUnmodifiable());

        // Mostramos la vista seleccionada y ocultamos las demás
        for (Node n : list) {
            if (n.getId().equals(viewId)) {
                n.setVisible(true);
                n.setManaged(true);
            } else {
                n.setVisible(false);
                n.setManaged(false);
            }
        }

        parentContainer.requestFocus();
    }

}
