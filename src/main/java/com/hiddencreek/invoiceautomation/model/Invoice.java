package com.hiddencreek.invoiceautomation.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import com.hiddencreek.invoiceautomation.model.LineItem;
import com.hiddencreek.invoiceautomation.extract.PositionAwareTextStripper;


public class Invoice{
    private int number;
    private List<LineItem> lineItems;
    private int totalShippedQty;
    private float netTotal;
    private float shippingTotal;
    private float invoiceTotal;

    public Invoice(List<PositionAwareTextStripper.TextChunk> chunks){
        List<Float> yValues = new ArrayList<>();
        StringBuilder itemNumber = new StringBuilder();
        for(PositionAwareTextStripper.TextChunk c : chunks){
            if(c.x() == 51.0) yValues.add(c.y());
            if(c.y() > 130 && c.y()<140 && c.x() > 50 && c.x() < 90){
                itemNumber.append(c.text());
            }
        }

        Float lastLineItemPos = Collections.max(yValues);
        StringBuilder netTotalBuilder = new StringBuilder();
        StringBuilder shippingTotalBuilder = new StringBuilder();
        StringBuilder invoiceTotalBuilder = new StringBuilder();

        for(PositionAwareTextStripper.TextChunk c : chunks){
            if(!c.text().equals("$") && !c.text().equals("_")){
                if(c.y() >= lastLineItemPos + 40 && c.y() <= lastLineItemPos +45
                        && c.x() > 570){
                    netTotalBuilder.append(c.text());
                }else if(c.y() >= lastLineItemPos + 46 
                        && c.y() <= lastLineItemPos + 55 && c.x() > 570){
                    shippingTotalBuilder.append(c.text());
                }else if(c.y() >= lastLineItemPos + 56 
                        && c.y() <= lastLineItemPos + 65 && c.x() > 570){
                    invoiceTotalBuilder.append(c.text());
                }
            }
        }

        number = Integer.parseInt(itemNumber.toString()); 
        this.lineItems = new ArrayList<>();
        createLineItem(yValues, chunks);
        setTotalShippedQty();
        netTotal= Float.parseFloat(netTotalBuilder.toString());
        shippingTotal = Float.parseFloat(shippingTotalBuilder.toString());
        invoiceTotal = Float.parseFloat(invoiceTotalBuilder.toString());
    }

    public void addLineItem(LineItem item){
        lineItems.add(item);
    }

    private void setTotalShippedQty(){
        totalShippedQty = 0;
        for(LineItem item : lineItems){
            if(item.getUnitOfMeasure().equals("EA")){
                totalShippedQty += item.getShipped();
            }else if(item.getUnitOfMeasure().equals("H")){
                totalShippedQty += item.getShipped() * 6;
            }else if(item.getUnitOfMeasure().equals("3pk")){
                totalShippedQty += item.getShipped() * 3;
            }
        }
    }

    private void createLineItem(List<Float> yValues,
            List<PositionAwareTextStripper.TextChunk> chunks){
        for(float y : yValues){
            LineItem item = new LineItem(y, chunks); 
            this.lineItems.add(item);
        }
    }

    private void setNetTotal(){
        netTotal = 0;
        for(LineItem item : lineItems){
            netTotal += item.getNetCost();
        }
    }

    @Override
    public String toString(){
        StringBuilder builder = new StringBuilder();
        builder.append("Invoice Number: " + this.number + "\n");
        for(LineItem item : lineItems){
            builder.append(item.toString() + "\n");
        }
        builder.append("Total shipped quantity = "  + this.totalShippedQty + "\n");
        builder.append("Net total = " + this.netTotal + "\n");
        builder.append("Shipping total = " + this.shippingTotal + "\n");
        builder.append("Invoice total = " + this.invoiceTotal + "\n\n");

        return builder.toString();
    }
}
