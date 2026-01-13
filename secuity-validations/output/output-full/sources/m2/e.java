package m2;

import android.os.Build;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends a.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f2189a;

    public e(f fVar) {
        this.f2189a = fVar;
    }

    @Override // a.a
    public final void B(Throwable th) {
        this.f2189a.f2190a.d(th);
    }

    @Override // a.a
    public final void C(i0.a aVar) {
        f fVar = this.f2189a;
        fVar.f2192c = aVar;
        i0.a aVar2 = fVar.f2192c;
        j jVar = fVar.f2190a;
        a2.b bVar = jVar.f2203g;
        d dVar = jVar.f2205i;
        Set<int[]> setA = Build.VERSION.SDK_INT >= 34 ? o.a() : r3.a.z();
        b1.m mVar = new b1.m();
        mVar.f449a = bVar;
        mVar.f450b = aVar2;
        mVar.f451c = dVar;
        if (!setA.isEmpty()) {
            for (int[] iArr : setA) {
                String str = new String(iArr, 0, iArr.length);
                mVar.u(str, 0, str.length(), 1, true, new b4.u(str, 1));
            }
        }
        fVar.f2191b = mVar;
        j jVar2 = fVar.f2190a;
        jVar2.getClass();
        ArrayList arrayList = new ArrayList();
        jVar2.f2197a.writeLock().lock();
        try {
            jVar2.f2199c = 1;
            arrayList.addAll(jVar2.f2198b);
            jVar2.f2198b.clear();
            jVar2.f2197a.writeLock().unlock();
            jVar2.f2200d.post(new h(arrayList, jVar2.f2199c, null));
        } catch (Throwable th) {
            jVar2.f2197a.writeLock().unlock();
            throw th;
        }
    }
}
