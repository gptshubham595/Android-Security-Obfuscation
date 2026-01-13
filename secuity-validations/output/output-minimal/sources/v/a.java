package v;

import java.util.ArrayList;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements d {

    /* renamed from: d, reason: collision with root package name */
    public static final int f5142d = 8;

    /* renamed from: a, reason: collision with root package name */
    private final Object f5143a;

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f5144b = s4.c(null, 1, null);

    /* renamed from: c, reason: collision with root package name */
    private Object f5145c;

    public a(Object obj) {
        this.f5143a = obj;
        this.f5145c = obj;
    }

    @Override // v.d
    public Object a() {
        return this.f5145c;
    }

    @Override // v.d
    public final void clear() {
        s4.a(this.f5144b);
        n(this.f5143a);
        m();
    }

    @Override // v.d
    public void d(Object obj) {
        s4.j(this.f5144b, a());
        n(obj);
    }

    @Override // v.d
    public void k() {
        n(s4.i(this.f5144b));
    }

    public final Object l() {
        return this.f5143a;
    }

    protected abstract void m();

    protected void n(Object obj) {
        this.f5145c = obj;
    }
}
