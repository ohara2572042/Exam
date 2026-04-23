<%-- 学生情報変更完了JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<c:import url="/common/base.jsp">
    <c:param name="title">
        得点管理システム
    </c:param>

    <c:param name="content">
        <div id="wrap_box">
            <h2 class="h3 mb-3 fw-norma bg-secondary bg-opacity-10 py-2 px-4">学生情報変更</h2>
            
            <div id="wrap_box">
                <p class="text-center py-3" style="background-color:#8cc3a9">変更が完了しました</p>

                <br>
                <br>
                <div class="text-center">
                    <a href="StudentList.action">学生一覧へ戻る</a>
                </div>
            </div>
        </div>
    </c:param>
</c:import>