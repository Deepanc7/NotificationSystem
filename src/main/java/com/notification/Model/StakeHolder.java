package com.notification.Model;

import com.notification.Enum.StakeHolderType;

public class StakeHolder {

    public String id;
    public StakeHolderType type;

    public StakeHolder(String id, StakeHolderType type) {
        this.id = id;
        this.type = type;
    }
}
