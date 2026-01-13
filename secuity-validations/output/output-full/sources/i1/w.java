package i1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final Comparator[] f1737a;

    /* renamed from: b, reason: collision with root package name */
    public static final q f1738b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i4 = 0;
        while (i4 < 2) {
            comparatorArr[i4] = new v(new v(i4 == 0 ? d.f1634c : d.f1633b));
            i4++;
        }
        f1737a = comparatorArr;
        f1738b = q.f1701v;
    }

    public static final void a(m mVar, ArrayList arrayList, b1.a aVar, b1.a aVar2, i.v vVar) {
        i iVar = mVar.f1674d;
        Object objG = iVar.f1665d.g(r.f1715m);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) aVar2.h(mVar)).booleanValue()) && ((Boolean) aVar.h(mVar)).booleanValue()) {
            arrayList.add(mVar);
        }
        if (zBooleanValue) {
            vVar.g(mVar.f1677g, b(mVar, aVar, aVar2, mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0)));
            return;
        }
        List listI = mVar.i((4 & 1) != 0 ? !mVar.f1672b : false, (4 & 2) == 0);
        int size = listI.size();
        for (int i4 = 0; i4 < size; i4++) {
            a((m) listI.get(i4), arrayList, aVar, aVar2, vVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce A[EDGE_INSN: B:53:0x00ce->B:32:0x00ce BREAK  A[LOOP:2: B:21:0x0066->B:31:0x00cb]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb A[LOOP:1: B:12:0x0044->B:34:0x00eb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ef A[EDGE_INSN: B:51:0x00ef->B:35:0x00ef BREAK  A[LOOP:1: B:12:0x0044->B:34:0x00eb], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.ArrayList b(i1.m r17, b1.a r18, b1.a r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i1.w.b(i1.m, b1.a, b1.a, java.util.List):java.util.ArrayList");
    }
}
