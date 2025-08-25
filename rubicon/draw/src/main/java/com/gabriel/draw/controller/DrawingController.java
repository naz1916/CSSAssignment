package com.gabriel.draw.controller;

import com.gabriel.draw.model.Ellipse;
import com.gabriel.draw.model.Rectangle;
import com.gabriel.draw.model.Line;
import com.gabriel.drawfx.DrawMode;
import com.gabriel.drawfx.ShapeMode;
import com.gabriel.draw.view.DrawingView;
import com.gabriel.drawfx.service.AppService;
import com.gabriel.drawfx.model.Shape;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class DrawingController implements MouseListener, MouseMotionListener {

    private final DrawingView drawingView;
    private final AppService appService;
    private Shape currentShape;

    public DrawingController(AppService appService, DrawingView drawingView) {
        this.appService = appService;
        this.drawingView = drawingView;

        drawingView.addMouseListener(this);
        drawingView.addMouseMotionListener(this);

        appService.setDrawMode(DrawMode.Idle);
        appService.setShapeMode(ShapeMode.Line);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        Point start = e.getPoint();
        switch (appService.getShapeMode()) {
            case Line -> currentShape = new Line(start, start);
            case Rectangle -> currentShape = new Rectangle(start, start);
            case Ellipse -> currentShape = new Ellipse(start, start);
        }

        if (currentShape != null) {
            drawingView.setCurrentShape(currentShape);
            appService.setDrawMode(DrawMode.MousePressed);
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (appService.getDrawMode() == DrawMode.MousePressed && currentShape != null) {
            currentShape.setEnd(e.getPoint());
            drawingView.setCurrentShape(currentShape);
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (appService.getDrawMode() == DrawMode.MousePressed && currentShape != null) {
            currentShape.setEnd(e.getPoint());
            drawingView.addShape(currentShape);
            currentShape = null;
            appService.setDrawMode(DrawMode.Idle);
        }
    }

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}
}
