package com.nes.OpsFlow.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class TaskPageRequest {

    private int page =1;
    private int size = 10;

    public void setPage(int page){
        this.page = Math.max(page,1);
    }

    public void setSize(int size){
        if (size <= 0){
            this.size=10;
            return;
        }
        this.size = Math.min(size, 100);
    }

    public int getOffset(){
        return (page -1) * size;
    }
}
