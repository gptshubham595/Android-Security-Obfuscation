package c4;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class v {

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f1499b = AtomicIntegerFieldUpdater.newUpdater(v.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f1500a;

    public v(Throwable th, boolean z4) {
        this.f1500a = th;
        this._handled$volatile = z4 ? 1 : 0;
    }

    public final boolean a() {
        return f1499b.get(this) != 0;
    }

    public final boolean c() {
        return f1499b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return k0.a(this) + '[' + this.f1500a + ']';
    }

    public /* synthetic */ v(Throwable th, boolean z4, int i5, v3.h hVar) {
        this(th, (i5 & 2) != 0 ? false : z4);
    }
}
