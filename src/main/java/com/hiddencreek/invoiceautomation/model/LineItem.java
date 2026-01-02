package com.hiddencreek.invoiceautomation.model;

import java.util.List;
import com.hiddencreek.invoiceautomation.extract.PositionAwareTextStripper;


public class LineItem{
    private String itemNo;
    private String description;
    private String unitOfMeasure;
    private int shipped;
    private float unitCost;
    private float netCost;

    public LineItem(float y, List<PositionAwareTextStripper.TextChunk> chunks){
            StringBuilder itemNoBuilder = new StringBuilder();
            StringBuilder descriptionBuilder = new StringBuilder();
            StringBuilder unitOfMeasureBuilder = new StringBuilder();
            StringBuilder shippedBuilder = new StringBuilder();
            StringBuilder unitCostBuilder = new StringBuilder();
            StringBuilder netCostBuilder = new StringBuilder();
            for(PositionAwareTextStripper.TextChunk c : chunks){
                if(Math.abs(c.y()-y) < 0.01){
                    if(c.x() < 85.0){
                        itemNoBuilder.append(c.text());
                    }else if(c.x() > 180 && c.x() < 188){
                        shippedBuilder.append(c.text());
                    }else if(c.x() > 200 && c.x() < 220){
                        unitOfMeasureBuilder.append(c.text());
                    }else if(c.x() >= 248 && c.x() < 300){
                        unitCostBuilder.append(c.text());
                    }else if(c.x() >= 533 && c.x() < 550){
                        netCostBuilder.append(c.text());
                    }
                } else if(Math.abs(c.y()-(y+10)) < 0.01){
                    if(c.text().equals("_")) break;
                        descriptionBuilder.append(c.text());
                }
            }
            itemNo = itemNoBuilder.toString();
            description = descriptionBuilder.toString();
            unitOfMeasure = unitOfMeasureBuilder.toString();
            shipped = Integer.parseInt(shippedBuilder.toString());
            unitCost = Float.parseFloat(unitCostBuilder.toString());
            netCost = Float.parseFloat(netCostBuilder.toString());
    }
    
    public String getItemNo(){
        return this.itemNo;
    }

    public void setItemNo(String itemNo){
        this.itemNo = itemNo;
    }

    public String getDescription(){
        return this.description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getUnitOfMeasure(){
        return this.unitOfMeasure;
    }

    public void setUnitOfMeasure(String unitOfMeasure){
        this.unitOfMeasure = unitOfMeasure;
    }
    
    public int getShipped(){
        return this.shipped;
    }

    public void setShipped(int shipped){
        this.shipped = shipped;
    }
    
    public float getUnitCost(){
        return this.unitCost;
    }

    public void setUnitCost(float unitCost){
        this.unitCost = unitCost;
    }

    public float getNetCost(){
        return this.netCost;
    }

    public void setNetCost(float netCost){
        this.netCost = netCost;
    }

    @Override
    public String toString(){
        return String.format(
                "itemNo = %s, description = %s, UM = %s, shipped = %d, unit cost = %f, net cost = %f",
                itemNo, description, unitOfMeasure, shipped, unitCost, netCost);
    }
}
