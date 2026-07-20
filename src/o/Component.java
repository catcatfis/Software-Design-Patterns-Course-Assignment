package o;

public abstract class Component {
    protected Mediator mediator;

    public void setMediator(Mediator mediator) {
        this.mediator = mediator;
    }

    public void changed() {
        if (mediator != null) {
            mediator.componentChanged(this);
        }
    }

    public abstract void update();
}
