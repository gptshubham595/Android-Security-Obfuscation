package d4;

import w3.u;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j extends i {

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f1095f;

    public j(Runnable runnable, long j4, boolean z4) {
        super(j4, z4);
        this.f1095f = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1095f.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f1095f;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(u.e(runnable));
        sb.append(", ");
        sb.append(this.f1093d);
        sb.append(", ");
        sb.append(this.f1094e ? "Blocking" : "Non-blocking");
        sb.append(']');
        return sb.toString();
    }
}
