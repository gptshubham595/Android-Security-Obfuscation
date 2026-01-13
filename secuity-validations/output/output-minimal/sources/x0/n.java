package x0;

import android.os.Build;
import android.view.MotionEvent;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    private final List f5927a;

    /* renamed from: b, reason: collision with root package name */
    private final d f5928b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5929c;

    /* renamed from: d, reason: collision with root package name */
    private final int f5930d;

    /* renamed from: e, reason: collision with root package name */
    private final int f5931e;

    /* renamed from: f, reason: collision with root package name */
    private int f5932f;

    public n(List list, d dVar) {
        MotionEvent motionEventC;
        this.f5927a = list;
        this.f5928b = dVar;
        this.f5929c = (Build.VERSION.SDK_INT < 29 || (motionEventC = c()) == null) ? 0 : motionEventC.getClassification();
        MotionEvent motionEventC2 = c();
        this.f5930d = l.a(motionEventC2 != null ? motionEventC2.getButtonState() : 0);
        MotionEvent motionEventC3 = c();
        this.f5931e = e0.b(motionEventC3 != null ? motionEventC3.getMetaState() : 0);
        this.f5932f = a();
    }

    private final int a() {
        MotionEvent motionEventC = c();
        if (motionEventC == null) {
            List list = this.f5927a;
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                w wVar = (w) list.get(i5);
                if (o.b(wVar)) {
                    return q.f5938a.e();
                }
                if (o.a(wVar)) {
                    return q.f5938a.d();
                }
            }
            return q.f5938a.c();
        }
        int actionMasked = motionEventC.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    switch (actionMasked) {
                        case 5:
                            break;
                        case 6:
                            break;
                        case 7:
                            break;
                        case 8:
                            return q.f5938a.f();
                        case 9:
                            return q.f5938a.a();
                        case 10:
                            return q.f5938a.b();
                        default:
                            return q.f5938a.g();
                    }
                }
                return q.f5938a.c();
            }
            return q.f5938a.e();
        }
        return q.f5938a.d();
    }

    public final List b() {
        return this.f5927a;
    }

    public final MotionEvent c() {
        d dVar = this.f5928b;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    public final int d() {
        return this.f5932f;
    }

    public final void e(int i5) {
        this.f5932f = i5;
    }

    public n(List list) {
        this(list, null);
    }
}
