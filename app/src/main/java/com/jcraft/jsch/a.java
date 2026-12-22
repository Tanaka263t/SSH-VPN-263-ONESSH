package com.jcraft.jsch;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((ChannelExec) this.b).run();
                break;
            case 1:
                ((ChannelShell) this.b).run();
                break;
            case 2:
                ((ChannelSubsystem) this.b).run();
                break;
            default:
                ((PortWatcher) this.b).run();
                break;
        }
    }
}
