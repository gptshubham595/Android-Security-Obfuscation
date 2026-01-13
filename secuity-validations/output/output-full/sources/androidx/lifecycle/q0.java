package androidx.lifecycle;

import java.util.Iterator;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final s2.a f224a = new s2.a();

    public final void a() {
        s2.a aVar = this.f224a;
        if (aVar == null || aVar.f2870d) {
            return;
        }
        aVar.f2870d = true;
        synchronized (aVar.f2867a) {
            try {
                Iterator it = aVar.f2868b.values().iterator();
                while (it.hasNext()) {
                    s2.a.a((AutoCloseable) it.next());
                }
                Iterator it2 = aVar.f2869c.iterator();
                while (it2.hasNext()) {
                    s2.a.a((AutoCloseable) it2.next());
                }
                aVar.f2869c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
