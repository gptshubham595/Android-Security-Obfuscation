package a0;

import java.util.Arrays;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public int f23a;

    /* renamed from: b, reason: collision with root package name */
    public Object f24b;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public m(java.util.List r7, b1.d1 r8) {
        /*
            r6 = this;
            r6.<init>()
            r6.f24b = r7
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            r2 = 0
            if (r0 < r1) goto L1d
            if (r8 == 0) goto L17
            java.lang.Object r0 = r8.f335f
            b1.d1 r0 = (b1.d1) r0
            java.lang.Object r0 = r0.f335f
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 == 0) goto L1d
            q0.f.e(r0)
        L1d:
            if (r8 == 0) goto L28
            java.lang.Object r0 = r8.f335f
            b1.d1 r0 = (b1.d1) r0
            java.lang.Object r0 = r0.f335f
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            goto L29
        L28:
            r0 = r2
        L29:
            if (r0 == 0) goto L2e
            r0.getButtonState()
        L2e:
            if (r8 == 0) goto L39
            java.lang.Object r0 = r8.f335f
            b1.d1 r0 = (b1.d1) r0
            java.lang.Object r0 = r0.f335f
            android.view.MotionEvent r0 = (android.view.MotionEvent) r0
            goto L3a
        L39:
            r0 = r2
        L3a:
            if (r0 == 0) goto L3f
            r0.getMetaState()
        L3f:
            if (r8 == 0) goto L4a
            java.lang.Object r8 = r8.f335f
            b1.d1 r8 = (b1.d1) r8
            java.lang.Object r8 = r8.f335f
            r2 = r8
            android.view.MotionEvent r2 = (android.view.MotionEvent) r2
        L4a:
            r8 = 0
            r0 = 3
            r1 = 2
            r3 = 1
            if (r2 == 0) goto L6a
            int r7 = r2.getActionMasked()
            if (r7 == 0) goto L68
            if (r7 == r3) goto L66
            if (r7 == r1) goto L64
            switch(r7) {
                case 5: goto L68;
                case 6: goto L66;
                case 7: goto L64;
                case 8: goto L62;
                case 9: goto L60;
                case 10: goto L5e;
                default: goto L5d;
            }
        L5d:
            goto L87
        L5e:
            r8 = 5
            goto L87
        L60:
            r8 = 4
            goto L87
        L62:
            r8 = 6
            goto L87
        L64:
            r8 = r0
            goto L87
        L66:
            r8 = r1
            goto L87
        L68:
            r8 = r3
            goto L87
        L6a:
            int r2 = r7.size()
        L6e:
            if (r8 >= r2) goto L64
            java.lang.Object r4 = r7.get(r8)
            v0.j r4 = (v0.j) r4
            boolean r5 = o.d.g(r4)
            if (r5 == 0) goto L7d
            goto L66
        L7d:
            boolean r4 = o.d.f(r4)
            if (r4 == 0) goto L84
            goto L68
        L84:
            int r8 = r8 + 1
            goto L6e
        L87:
            r6.f23a = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a0.m.<init>(java.util.List, b1.d1):void");
    }

    public void a(long j4) {
        if (b(j4)) {
            return;
        }
        int i4 = this.f23a;
        long[] jArrCopyOf = (long[]) this.f24b;
        if (i4 >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i4 + 1, jArrCopyOf.length * 2));
            p3.g.d(jArrCopyOf, "copyOf(...)");
            this.f24b = jArrCopyOf;
        }
        jArrCopyOf[i4] = j4;
        if (i4 >= this.f23a) {
            this.f23a = i4 + 1;
        }
    }

    public boolean b(long j4) {
        int i4 = this.f23a;
        for (int i5 = 0; i5 < i4; i5++) {
            if (((long[]) this.f24b)[i5] == j4) {
                return true;
            }
        }
        return false;
    }

    public void c(long j4) {
        int i4 = this.f23a;
        int i5 = 0;
        while (i5 < i4) {
            if (j4 == ((long[]) this.f24b)[i5]) {
                int i6 = this.f23a - 1;
                while (i5 < i6) {
                    long[] jArr = (long[]) this.f24b;
                    int i7 = i5 + 1;
                    jArr[i5] = jArr[i7];
                    i5 = i7;
                }
                this.f23a--;
                return;
            }
            i5++;
        }
    }

    public m(n nVar, int i4) {
        this.f24b = nVar;
        this.f23a = i4;
    }
}
