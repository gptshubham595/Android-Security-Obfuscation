package x0;

import android.view.MotionEvent;
import java.util.List;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private final i.v f5895a;

    /* renamed from: b, reason: collision with root package name */
    private final y f5896b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f5897c;

    public d(i.v vVar, y yVar) {
        this.f5895a = vVar;
        this.f5896b = yVar;
    }

    public final boolean a(long j5) {
        Object obj;
        List listB = this.f5896b.b();
        int size = listB.size();
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = listB.get(i5);
            if (v.b(((z) obj).d(), j5)) {
                break;
            }
            i5++;
        }
        z zVar = (z) obj;
        if (zVar != null) {
            return zVar.a();
        }
        return false;
    }

    public final i.v b() {
        return this.f5895a;
    }

    public final MotionEvent c() {
        return this.f5896b.a();
    }

    public final boolean d() {
        return this.f5897c;
    }
}
