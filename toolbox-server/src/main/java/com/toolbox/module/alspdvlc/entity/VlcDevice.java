package com.toolbox.module.alspdvlc.entity;

import com.toolbox.common.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * VLC 鐠佹儳顦€圭偘缍嬮敍灞炬Ё鐏?{@code vlc_device} 鐞涖劊鈧? * 濮ｅ繑娼拋鏉跨秿鐎电懓绨叉稉鈧稉?IPC 閹藉嫬鍎氭径杈剧礉閸栧懎鎯?RTSP 閸︽澘娼冮妴浣筋吇鐠囦椒淇婇幁顖氬挤閸氼垳鏁ら悩鑸碘偓浣碘偓? */
@Data
@EqualsAndHashCode(callSuper = true)
public class VlcDevice extends BaseEntity {

    /** 鐠佹儳顦崥宥囆為敍灞筋洤"婢堆冨泛閹藉嫬鍎氭径? */
    private String name;

    /** RTSP 濞翠礁婀撮崸鈧敍灞借埌婵?{@code rtsp://192.168.1.64:554/stream1} */
    private String rtspUrl;

    /** 閹藉嫬鍎氭径瀵告瑜版洜鏁ら幋宄版倳閿涘牆褰查柅澶涚礆 */
    private String username;

    /** 閹藉嫬鍎氭径瀵告瑜版洖鐦戦惍渚婄礄閸欘垶鈧绱?*/
    private String password;

    /** 鐠佹儳顦悩鑸碘偓渚婄窗0-閸嬫粎鏁ら敍?-閸氼垳鏁ら妴鍌氫粻閻劎娈戠拋鎯ь槵娑撳秳绱伴崷銊︽尡閺€鎯ф珤娑擃厽妯夌粈?*/
    private Integer status;

    /** 閹烘帒绨崣鍑ょ礉閺佹澘鈧壈绉虹亸蹇氱Ш闂堢姴澧犻敍宀€鏁ゆ禍搴㈠付閸掓儼顔曟径鍥у灙鐞涖劌鐫嶇粈娲€庢惔?*/
    private Integer sortOrder;

    /** 婢跺洦鏁炴穱鈩冧紖閿涘苯顩х€瑰顥婃担宥囩枂閵嗕礁鐎烽崣椋庣搼 */
    private String remark;
}
