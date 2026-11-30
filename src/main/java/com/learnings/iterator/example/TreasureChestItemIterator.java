package com.learnings.iterator.example;


public class TreasureChestItemIterator implements Iterator<Item> {

    private final TreasureChest treasureChest;
    private int index;
    private final ItemType type;

    public TreasureChestItemIterator(TreasureChest treasureChest, ItemType itemType) {
        this.treasureChest = treasureChest;
        this.type = itemType;
        this.index = -1;
    }

    @Override
    public boolean hasNext() {
        return findNextIdx() != -1;
    }

    @Override
    public Item next() {
        index = findNextIdx();
        if (index != -1) {
            return treasureChest.getItems().get(index);
        }
        return null;
    }

    private int findNextIdx() {
        var items = treasureChest.getItems();
        var tempIdx = index;
        while (true) {
            tempIdx++;
            if (tempIdx >= items.size()) {
                tempIdx = -1;
                break;
            }
            if (type.equals(ItemType.ANY) || items.get(tempIdx).getItemType().equals(type)) {
                break;
            }
        }
        return tempIdx;
    }
}
