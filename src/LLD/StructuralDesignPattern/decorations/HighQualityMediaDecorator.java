package LLD.StructuralDesignPattern.decorations;

import LLD.StructuralDesignPattern.medias.Media;

public class HighQualityMediaDecorator extends MediaDecorator{


    public HighQualityMediaDecorator(Media decoratedMedia) {
        super(decoratedMedia);
    }

    @Override
    public void play() {
        super.play();
        System.out.println("Enhancing playback quality");
    }
}
