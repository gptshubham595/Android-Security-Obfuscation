package x0;

import android.view.MotionEvent;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final long f5975a;

    /* renamed from: b, reason: collision with root package name */
    private final List f5976b;

    /* renamed from: c, reason: collision with root package name */
    private MotionEvent f5977c;

    public y(long j5, List list, MotionEvent motionEvent) {
        this.f5975a = j5;
        this.f5976b = list;
        this.f5977c = motionEvent;
    }

    public final MotionEvent a() {
        return this.f5977c;
    }

    public final List b() {
        return this.f5976b;
    }

    public final void c(MotionEvent motionEvent) {
        this.f5977c = motionEvent;
    }
}
