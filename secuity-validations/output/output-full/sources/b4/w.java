package b4;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import w3.e0;
import w3.f0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class w {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f637b = AtomicIntegerFieldUpdater.newUpdater(w.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* renamed from: a, reason: collision with root package name */
    public e0[] f638a;

    public final void a(e0 e0Var) {
        e0Var.d((f0) this);
        e0[] e0VarArr = this.f638a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f637b;
        if (e0VarArr == null) {
            e0VarArr = new e0[4];
            this.f638a = e0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= e0VarArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(e0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            p3.g.d(objArrCopyOf, "copyOf(...)");
            e0VarArr = (e0[]) objArrCopyOf;
            this.f638a = e0VarArr;
        }
        int i4 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i4 + 1);
        e0VarArr[i4] = e0Var;
        e0Var.f3661e = i4;
        c(i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w3.e0 b(int r9) {
        /*
            r8 = this;
            w3.e0[] r0 = r8.f638a
            p3.g.b(r0)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = b4.w.f637b
            int r2 = r1.get(r8)
            r3 = -1
            int r2 = r2 + r3
            r1.set(r8, r2)
            int r2 = r1.get(r8)
            if (r9 >= r2) goto L7a
            int r2 = r1.get(r8)
            r8.d(r9, r2)
            int r2 = r9 + (-1)
            int r2 = r2 / 2
            if (r9 <= 0) goto L3a
            r4 = r0[r9]
            p3.g.b(r4)
            r5 = r0[r2]
            p3.g.b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 >= 0) goto L3a
            r8.d(r9, r2)
            r8.c(r2)
            goto L7a
        L3a:
            int r2 = r9 * 2
            int r4 = r2 + 1
            int r5 = r1.get(r8)
            if (r4 < r5) goto L45
            goto L7a
        L45:
            w3.e0[] r5 = r8.f638a
            p3.g.b(r5)
            int r2 = r2 + 2
            int r6 = r1.get(r8)
            if (r2 >= r6) goto L63
            r6 = r5[r2]
            p3.g.b(r6)
            r7 = r5[r4]
            p3.g.b(r7)
            int r6 = r6.compareTo(r7)
            if (r6 >= 0) goto L63
            goto L64
        L63:
            r2 = r4
        L64:
            r4 = r5[r9]
            p3.g.b(r4)
            r5 = r5[r2]
            p3.g.b(r5)
            int r4 = r4.compareTo(r5)
            if (r4 > 0) goto L75
            goto L7a
        L75:
            r8.d(r9, r2)
            r9 = r2
            goto L3a
        L7a:
            int r9 = r1.get(r8)
            r9 = r0[r9]
            p3.g.b(r9)
            r2 = 0
            r9.d(r2)
            r9.f3661e = r3
            int r1 = r1.get(r8)
            r0[r1] = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b4.w.b(int):w3.e0");
    }

    public final void c(int i4) {
        while (i4 > 0) {
            e0[] e0VarArr = this.f638a;
            p3.g.b(e0VarArr);
            int i5 = (i4 - 1) / 2;
            e0 e0Var = e0VarArr[i5];
            p3.g.b(e0Var);
            e0 e0Var2 = e0VarArr[i4];
            p3.g.b(e0Var2);
            if (e0Var.compareTo(e0Var2) <= 0) {
                return;
            }
            d(i4, i5);
            i4 = i5;
        }
    }

    public final void d(int i4, int i5) {
        e0[] e0VarArr = this.f638a;
        p3.g.b(e0VarArr);
        e0 e0Var = e0VarArr[i5];
        p3.g.b(e0Var);
        e0 e0Var2 = e0VarArr[i4];
        p3.g.b(e0Var2);
        e0VarArr[i4] = e0Var;
        e0VarArr[i5] = e0Var2;
        e0Var.f3661e = i4;
        e0Var2.f3661e = i5;
    }
}
