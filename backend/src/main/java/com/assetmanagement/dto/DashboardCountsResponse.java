package com.assetmanagement.dto;



      public class DashboardCountsResponse {

        private long totalEmployees;
        private long totalAssets;
        private long assignedAssets;
        private long availableAssets;
        private long overdueAssets;
        private long lostAssets;
        private long openTickets;

        public long getTotalEmployees() {
            return totalEmployees;
        }

        public void setTotalEmployees(long totalEmployees) {
            this.totalEmployees = totalEmployees;
        }

        public long getTotalAssets() {
            return totalAssets;
        }

        public void setTotalAssets(long totalAssets) {
            this.totalAssets = totalAssets;
        }

        public long getAssignedAssets() {
            return assignedAssets;
        }

        public void setAssignedAssets(long assignedAssets) {
            this.assignedAssets = assignedAssets;
        }

        public long getAvailableAssets() {
            return availableAssets;
        }

        public void setAvailableAssets(long availableAssets) {
            this.availableAssets = availableAssets;
        }

        public long getOverdueAssets() {
            return overdueAssets;
        }

        public void setOverdueAssets(long overdueAssets) {
            this.overdueAssets = overdueAssets;
        }

        public long getLostAssets() {
            return lostAssets;
        }

        public void setLostAssets(long lostAssets) {
            this.lostAssets = lostAssets;
        }

        public long getOpenTickets() {
            return openTickets;
        }

        public void setOpenTickets(long openTickets) {
            this.openTickets = openTickets;
        }
    }
