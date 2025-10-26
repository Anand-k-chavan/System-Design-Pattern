package LLD.StructuralDesignPattern.decorations;

import LLD.StructuralDesignPattern.medias.Media;

public abstract class MediaDecorator implements Media {

    protected Media decoratedMedia;

    public MediaDecorator(Media decoratedMedia) {
        this.decoratedMedia = decoratedMedia;
    }

    public void play(){
        this.decoratedMedia.play();
    }
}
